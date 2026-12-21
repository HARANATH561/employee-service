package com.rest;



import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Path("/students")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StudentResource {

    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public StudentResource() {
        students.put(1L, new Student(1L, "Ananya", "Computer Science", 8.9));
        students.put(2L, new Student(2L, "Rohan", "Electronics", 8.2));
        idGenerator.set(3);
    }

    // 1. GET all students + optional Query Parameters (?department=...&minGpa=...)
    // Example: GET /students?department=Computer Science&minGpa=8.5
    @GET
    public List<Student> getAll(
            @QueryParam("department") String department,
            @QueryParam("minGpa") Double minGpa) {

        return students.values().stream()
                .filter(s -> department == null || department.isBlank()
                        || s.getDepartment().equalsIgnoreCase(department))
                .filter(s -> minGpa == null || s.getGpa() >= minGpa)
                .sorted(Comparator.comparing(Student::getId))
                .toList();
    }

    // 2. GET single student by Path Parameter
    // Example: GET /students/1
    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Student student = students.get(id);
        if (student == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Student not found with id " + id))
                    .build();
        }
        return Response.ok(student).build();
    }

    // 3. POST new student (JSON request body -> 201 Created JSON response)
    // Example: POST /students with {"name":"Meera","department":"Computer Science","gpa":9.1}
    @POST
    public Response create(Student request) {
        long newId = idGenerator.getAndIncrement();
        Student created = new Student(newId, request.getName(), request.getDepartment(), request.getGpa());
        students.put(newId, created);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    // 4. PUT update existing student by Path Parameter + JSON request body
    // Example: PUT /students/1 with {"name":"Ananya","department":"Computer Science","gpa":9.2}
    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Student request) {
        if (!students.containsKey(id)) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Student not found with id " + id))
                    .build();
        }
        Student updated = new Student(id, request.getName(), request.getDepartment(), request.getGpa());
        students.put(id, updated);
        return Response.ok(updated).build();
    }

    // 5. DELETE student by Path Parameter
    // Example: DELETE /students/2
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        Student removed = students.remove(id);
        if (removed == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Map.of("error", "Student not found with id " + id))
                    .build();
        }
        return Response.noContent().build();
    }
}