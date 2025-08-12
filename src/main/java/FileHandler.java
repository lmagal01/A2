import javiergs.tulip.GitHubHandler;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FileHandler {
    /**
     * FileHandler reads in a Github Folder from user input, reads
     * the files and returns back a list of files and their size
     *
     * @author Luis Magallon
     * @version 2.0
     */
    List<String> x;
    GitHubHandler handler;

    public String[] readFileNames(String url) throws IOException {


        String[] git = url.split("/");
        String owner = git[3];
        String repo = git[4];
        String path = url.substring(url.indexOf(repo)+repo.length());
        handler = new GitHubHandler(owner, repo);
        x = handler.listFiles(path);

        System.out.println(x.toString() + "files num: " + x.size());


        // System.out.println(handler.getFileContent("/README.md"));
//        File dir = new File(path);
//
//        File[] files = dir.listFiles();

        String[] fileNames = new String[x.size()];


        for(int i = 0; i < x.size(); i++)
        {
            fileNames[i] = x.get(i);
        }

        return fileNames;

    }

    public int[] getFileSize(String[] files) throws IOException {
        int fileSize[] = new int[files.length];
        for(int i = 0; i < files.length; i++)
        {
            String content = handler.getFileContent(x.get(i));
            String[] lines = content.split("\n");
            int lineCount = lines.length;
            System.out.println(x.get(i) + "has -> " + lineCount + " lines");
            fileSize[i] = lineCount;

        }
        return fileSize;
    }
}
