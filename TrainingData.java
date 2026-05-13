import java.util.*;

public class TrainingData {

    public static Map<String, List<String>> getTrainingData() {

        Map<String, List<String>> data = new HashMap<>();

        data.put("greeting", Arrays.asList("hello", "hi", "good morning", "good evening"));
        data.put("bye", Arrays.asList("bye", "goodbye", "see you", "see you later"));

        data.put("java", Arrays.asList("what is java", "java programming", "about java"));
        data.put("python", Arrays.asList("what is python", "python programming", "about python"));
        data.put("ai", Arrays.asList("what is ai", "artificial intelligence", "about ai"));
        data.put("ml", Arrays.asList("what is machine learning", "about ml", "machine learning meaning"));
        data.put("stock", Arrays.asList("stock market", "share market", "stock trading"));
        data.put("database", Arrays.asList("what is database", "sql", "mysql"));
        data.put("oop", Arrays.asList("what is oop", "object oriented programming", "oops concepts"));
        data.put("html", Arrays.asList("what is html", "html meaning"));
        data.put("css", Arrays.asList("what is css", "css meaning"));
        data.put("javascript", Arrays.asList("what is javascript", "js meaning"));
        data.put("react", Arrays.asList("what is react", "react js"));
        data.put("spring", Arrays.asList("what is spring boot", "spring framework"));
        data.put("cloud", Arrays.asList("what is cloud computing", "cloud meaning"));
        data.put("cyber", Arrays.asList("what is cybersecurity", "cyber security"));
        data.put("blockchain", Arrays.asList("what is blockchain", "blockchain meaning"));
        data.put("data", Arrays.asList("what is data science", "data science meaning"));
        data.put("algorithm", Arrays.asList("what is algorithm", "define algorithm"));
        data.put("network", Arrays.asList("what is networking", "computer network"));
        data.put("os", Arrays.asList("what is operating system", "define os"));
        data.put("compiler", Arrays.asList("what is compiler", "define compiler"));
        data.put("interview", Arrays.asList("interview tips", "how to prepare interview"));
        data.put("resume", Arrays.asList("how to make resume", "resume tips"));
        data.put("motivation", Arrays.asList("motivate me", "i am sad"));
        data.put("time", Arrays.asList("what is time management", "time management tips"));
        data.put("internet", Arrays.asList("what is internet", "define internet"));
        data.put("api", Arrays.asList("what is api", "define api"));
        data.put("git", Arrays.asList("what is git", "version control"));
        data.put("docker", Arrays.asList("what is docker", "docker meaning"));

        return data;
    }
}