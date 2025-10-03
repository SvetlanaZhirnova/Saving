import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {

    public static void main(String[] args) {

        GameProgress progress1 = new GameProgress(100, 3, 5, 1250.5);
        GameProgress progress2 = new GameProgress(85, 5, 8, 2450.7);
        GameProgress progress3 = new GameProgress(60, 7, 12, 4890.2);

        List<String> savedFiles = new ArrayList<>();

        String savePath1 = "C:/SavingGames/Saving/save1.dat";
        String savePath2 = "C:/SavingGames/Saving/save2.dat";
        String savePath3 = "C:/SavingGames/Saving/save3.dat";

        saveGame(savePath1, progress1);
        saveGame(savePath2, progress2);
        saveGame(savePath3, progress3);

        savedFiles.add(savePath1);
        savedFiles.add(savePath2);
        savedFiles.add(savePath3);

        String zipPath = "C:/SavingGames/Saving/saves.zip";
        zipFiles(zipPath, savedFiles);

        deleteFiles(savedFiles);

        System.out.println("Операция завершена успешно!");
    }

    public static void saveGame(String filePath, GameProgress progress) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(progress);
            System.out.println("Сохранение создано: " + filePath);

        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }

    public static void zipFiles(String zipPath, List<String> filesToZip) {
        try (FileOutputStream fos = new FileOutputStream(zipPath);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            for (String filePath : filesToZip) {
                File file = new File(filePath);
                if (file.exists()) {
                    try (FileInputStream fis = new FileInputStream(file)) {
                        ZipEntry entry = new ZipEntry(file.getName());
                        zos.putNextEntry(entry);

                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = fis.read(buffer)) > 0) {
                            zos.write(buffer, 0, length);
                        }

                        zos.closeEntry();
                        System.out.println("Файл добавлен в архив: " + filePath);

                    } catch (IOException e) {
                        System.out.println("Ошибка при чтении файла " + filePath + ": " + e.getMessage());
                    }
                } else {
                    System.out.println("Файл не найден: " + filePath);
                }
            }

        } catch (IOException e) {
            System.out.println("Ошибка при создания архива: " + e.getMessage());
        }
    }

    public static void deleteFiles(List<String> filesToDelete) {
        for (String filePath : filesToDelete) {
            File file = new File(filePath);
            if (file.exists()) {
                if (file.delete()) {
                    System.out.println("Файл удален: " + filePath);
                } else {
                    System.out.println("Не удалось удалить файл: " + filePath);
                }
            }
        }
    }
}