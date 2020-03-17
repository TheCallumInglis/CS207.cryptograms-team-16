//import com.google.gson.JsonObject;
//import org.json.JSONException;
//import org.json.JSONObject;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class FileService {

    private final String filepath = "src/main/resources/";
    private final String filename;

    FileService(String filename) {
        this.filename = filename;
    }

    /**
     * Load all lines from given file into an array list
     * NOTE: If opening a users' saved cryptogram, then there will only be one item in the ArrayList
     * @return ArrayList of cryptograms from this file
     */
    ArrayList<String> read() {
        ArrayList<String> lines = new ArrayList<>();

        File file = new File(filepath + filename);

        try {
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine())
                lines.add(sc.nextLine());

        } catch (IOException e) {
            System.out.println("Unable to locate file. Please ensure this file exists: " + filepath + filename);
            return null;
        }

        return lines;
    }

//    /**
//     * Save a provided JSON object to the specified file
//     * @param object JSON Object to be saved
//     * @return If the file was created successfully
//     */
//    boolean save(JsonObject object) {
//
//        File file = new File(this.filepath + this.filename);
//
//        //noinspection ResultOfMethodCallIgnored
//        file.getParentFile().mkdirs();// Ensure all parent directories are made
//
//        try {
//            FileOutputStream fileOutputStream = new FileOutputStream(file, false); // Override file if exists, otherwise create new
//            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(fileOutputStream));
//            bw.write(object.toString());
//            bw.close();
//
//            return true;
//
//        } catch (IOException e) {
//            System.out.println("An error occurred whilst trying to save the file: " + e);
//        }
//
//        return false;
//    }

//    /**
//     * Try to open a JSON file
//     * @return JSON object, or NULL if not found
//     */
//    JSONObject loadGame() {
//
//        File file = new File(this.filepath + this.filename);
//        StringBuilder output = new StringBuilder();
//
//        try {
//            Scanner sc = new Scanner(file);
//
//            while (sc.hasNextLine()) {
//                output.append(sc.nextLine());
//            }
//
//        } catch (IOException e) { return null; }
//
//        // No file found
//        if (output.toString().equals("")) { return null; }
//
//        // Convert to JSON
//        try {
//            return new JSONObject(output.toString());
//
//        }catch (JSONException err){
//            System.out.println("Error " + err.toString());
//            return null;
//        }
//    }
}
