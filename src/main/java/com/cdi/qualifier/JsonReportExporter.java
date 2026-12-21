package com.cdi.qualifier;


import jakarta.enterprise.context.ApplicationScoped;

@Json
@ApplicationScoped
public class JsonReportExporter implements ReportExporter {
    @Override
    public String export(String data) {
        return "{\"report\":\"" + data + "\"}";
    }
}