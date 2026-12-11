package com.haranath.crudhardcode;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

@Path("/employees")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmployeeResource {

    private static final List<Employee> employees = new ArrayList<>();

//    static
//    {
//        employees.add(new Employee(1L, "Haranath", "IT"));
//        employees.add(new Employee(2L, "Ravi", "HR"));
//    }

    @GET
    public List<Employee> getAllEmployees()
    {
        return employees;
    }

    @GET
    @Path("/{id}")
    public Response getEmployeeById(@PathParam("id") Long id)
    {

        for (Employee employee : employees)
        {
            if (employee.id.equals(id))
            {
                return Response.ok(employee).build();
            }
        }

        return Response.status(Response.Status.NOT_FOUND)
                .entity("Employee not found")
                .build();
    }

    @POST
    public Response createEmployee(Employee employee) {

        employees.add(employee);

        return Response.status(Response.Status.CREATED)
                .entity(employee)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response updateEmployee(@PathParam("id") Long id,
                                   Employee updatedEmployee) {

        for (Employee employee : employees) {

            if (employee.id.equals(id)) {

                employee.name = updatedEmployee.name;
                employee.department = updatedEmployee.department;

                return Response.ok(employee).build();
            }
        }

        return Response.status(Response.Status.NOT_FOUND)
                .entity("Employee not found")
                .build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteEmployee(@PathParam("id") Long id) {

        boolean removed = employees.removeIf(
                employee -> employee.id.equals(id));

        if (removed) {
            return Response.ok("Employee deleted").build();
        }

        return Response.status(Response.Status.NOT_FOUND)
                .entity("Employee not found")
                .build();
    }
}