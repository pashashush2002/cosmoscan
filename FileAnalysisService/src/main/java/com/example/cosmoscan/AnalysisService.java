package com.example.cosmoscan;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

@NoArgsConstructor
@Service
public class AnalysisService {

    public boolean analiseExt(String filename) {
        String extension = filename.substring(filename.indexOf("."));
        return !extension.equals("pdf") && (!extension.equals("doc")) && (!extension.equals("txt"));
    }

    public boolean analiseSize(Long size) {
        return size <= 10 * 1024 * 1024;
    }

    public void addReport(Params params, Long id) throws IOException {
        boolean isExt = analiseExt(params.getFilename());
        boolean isSize = analiseSize(params.getMB());
        boolean isValid = isExt && isSize;
        Status status;
        if (isValid) {
            status = Status.ACCEPTED;
        }
        else {
            status = Status.REVISION_REQUIRED;
        }
        Report report = new Report(status, isExt, isSize);
        report.parseToFile(id);
    }

    public String getReports(Long id) throws IOException{
        String filename = System.getProperty("user.dir") +  File.separator + "reports" + File.separator + id.toString() +
                File.separator;
        String answer = "Статус\t\t\t\t\tЗамечания\n";
        File dir = new File(filename);
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                FileReader reader = new FileReader(file);
                List<String> lines = reader.readAllLines();
                String status = lines.getFirst().substring(lines.getFirst().lastIndexOf("Статус: ") + 8);
                answer += status;
                boolean not_first_string = false;
                if (lines.size() != 1) {
                    for (String line : lines) {
                        if (line.equals(lines.getFirst())) {
                            answer += '\t';
                        }
                        else{
                            if (!not_first_string) {
                                answer += "\t" + line + "\n";
                                not_first_string = true;
                            }
                            else {
                                answer += "\t\t\t\t" + line + "\n";
                            }
                        }
                    }
                }
                else {
                    answer += '\n';
                }
                answer += "-------------------------------------------------------------\n";
                reader.close();
            }
        }
        return answer;
    }
}
