package org.example.utils;

import java.io.File;

public class DataFileUtils {

    public static boolean checkFileExist(String filePath) {
        try {
            File file = new File(filePath);
            if (file.exists()) {
                if (file.isFile()) {
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
