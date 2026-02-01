package com.project.data.exporter.writer;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface ExportFileWriter {
    void writeRows(List<Map<String, Object>> rows) throws IOException;
    File finish() throws IOException;
    void deleteTmpFile();
}
