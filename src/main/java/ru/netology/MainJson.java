package ru.netology;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainJson {
    static void main() {
        List<Employee> staff = parseJson("new_data.json");
        staff.forEach(System.out::println);
    }

    private static List<Employee> parseJson(String filename) {
        JSONParser parser = new JSONParser();
        List<Employee> list = new ArrayList<>();
        try {
            Object obj = parser.parse(new FileReader(filename));
            JSONArray jsonArr = (JSONArray) obj;
            GsonBuilder builder = new GsonBuilder();
            Gson gson = builder.create();
            for (Object elem : jsonArr) {
                Employee emp = gson.fromJson(elem.toString(), Employee.class);
                list.add(emp);
            }
        } catch (IOException | ParseException e) {
            e.printStackTrace();
        }
        return list;
    }

}
