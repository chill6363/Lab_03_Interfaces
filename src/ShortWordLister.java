import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.StringTokenizer;

import static java.nio.file.StandardOpenOption.CREATE;

public class ShortWordLister
{
    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        StringTokenizer tokenizer;
        String rec = "";
        String word = "";
        ShortWordFilter filter = new ShortWordFilter();

        try {
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if(chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
            {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();
                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                int line = 0;
                while (reader.ready())
                {
                    rec = reader.readLine();
                    line++;
                    tokenizer = new StringTokenizer(rec);
                    while(tokenizer.hasMoreTokens())
                    {
                        word = tokenizer.nextToken();
                        if (filter.accept(word))
                        {
                            System.out.println(word);
                        }
                    }
                }
                reader.close();
                System.out.println("\n\nData file read.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
