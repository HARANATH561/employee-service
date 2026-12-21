package com.cdi.qualifier;


import jakarta.enterprise.context.ApplicationScoped;

@Csv
@ApplicationScoped
public class CsvReportExporter implements ReportExporter {
    @Override
    public String export(String data) {
        return "CSV -> " + data.replace(" ", ",");
    }
}