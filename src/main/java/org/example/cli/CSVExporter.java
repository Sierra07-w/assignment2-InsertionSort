package org.example.cli;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Very small CSV writer helper
 */
public class CSVExporter {
    private final String path;

    public CSVExporter(String path) { this.path = path; }

    public void writeHeader() throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            pw.println("n,distribution,trial,time_ns,comparisons,swaps,array_accesses");
        }
    }

    public void appendRow(String row) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path, true))) {
            pw.println(row);
        }
    }
}