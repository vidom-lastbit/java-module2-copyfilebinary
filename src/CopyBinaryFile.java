import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Scanner;

public class CopyBinaryFile {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Nhập tệp nguồn (source file): ");
            String sourcePath = scanner.nextLine();
            
            System.out.print("Nhập tệp đích (target file): ");
            String targetPath = scanner.nextLine();

            File sourceFile = new File(sourcePath);
            File targetFile = new File(targetPath);

            if (!sourceFile.exists()) {
                System.err.println("Lỗi: Tệp nguồn không tồn tại.");
                return;
            }

            if (targetFile.exists()) {
                System.err.println("Lỗi: Tệp đích đã tồn tại.");
                return;
            }

            long totalBytesCopied = 0;
            try (InputStream is = new FileInputStream(sourceFile);
                 OutputStream os = new FileOutputStream(targetFile)) {
                
                byte[] buffer = new byte[4096];
                int length;
                
                while ((length = is.read(buffer)) > 0) {
                    os.write(buffer, 0, length);
                    totalBytesCopied += length;
                }
                
                System.out.println("Sao chép tệp thành công.");
                System.out.println("Tổng số byte đã sao chép: " + totalBytesCopied);

            } catch (IOException e) {
                System.err.println("Đã xảy ra lỗi trong quá trình sao chép: " + e.getMessage());
            }
        }
    }
}