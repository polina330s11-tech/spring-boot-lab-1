package com.example.MyFirstTestAppSpringBoot.hello;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private ArrayList<String> values;
    private HashMap<Integer, String> entries;

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }

    @GetMapping("/update-array")
    public synchronized String updateArrayList(@RequestParam("s") String s) {
        if (values == null) {
            values = new ArrayList<>();
        }
        values.add(s);
        return "Added to ArrayList: " + s;
    }

    @GetMapping("/show-array")
    public synchronized List<String> showArrayList() {
        return values == null ? List.of() : new ArrayList<>(values);
    }

    @GetMapping("/update-map")
    public synchronized String updateHashMap(@RequestParam("s") String s) {
        if (entries == null) {
            entries = new HashMap<>();
        }
        entries.put(entries.size() + 1, s);
        return "Added to HashMap: " + s;
    }

    @GetMapping("/show-map")
    public synchronized Map<Integer, String> showHashMap() {
        return entries == null ? Map.of() : new HashMap<>(entries);
    }

    @GetMapping("/show-all-lenght")
    public synchronized String showAllLenght() {
        int arraySize = values == null ? 0 : values.size();
        int mapSize = entries == null ? 0 : entries.size();
        return "ArrayList: " + arraySize + ", HashMap: " + mapSize;
    }
}