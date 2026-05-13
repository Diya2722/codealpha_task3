public class ChatbotEngine {

    private NLPProcessor nlp;
    private NaiveBayesClassifier classifier;

    public ChatbotEngine() {

        nlp = new NLPProcessor();
        classifier = new NaiveBayesClassifier();
        classifier.train(TrainingData.getTrainingData());
    }

    public String getReply(String userInput) {

        String processed = nlp.process(userInput);

        String category = classifier.predict(processed);

        if (category == null) {
            return "Sorry, I didn't understand.";
        }

        switch (category) {

            case "greeting":
                return "Hello! How can I assist you today?";

            case "bye":
                return "Goodbye! Have a great day!";

            case "java":
                return "Java is an object-oriented programming language used for building applications.";

            case "python":
                return "Python is a simple and powerful programming language used in AI and web development.";

            case "ai":
                return "Artificial Intelligence is the simulation of human intelligence by machines.";

            case "ml":
                return "Machine Learning is a branch of AI that allows systems to learn from data.";

            case "stock":
                return "Stock market is a place where shares of companies are bought and sold.";

            case "database":
                return "A database is an organized collection of data stored electronically.";

            case "oop":
                return "OOP stands for Object-Oriented Programming using concepts like class and object.";

            case "html":
                return "HTML is used to create structure of web pages.";

            case "css":
                return "CSS is used to style web pages.";

            case "javascript":
                return "JavaScript is used to make websites interactive.";

            case "react":
                return "React is a JavaScript library for building user interfaces.";

            case "spring":
                return "Spring Boot is a Java framework used for building backend applications.";

            case "cloud":
                return "Cloud computing means delivering services over the internet.";

            case "cyber":
                return "Cybersecurity protects systems from digital attacks.";

            case "blockchain":
                return "Blockchain is a decentralized digital ledger technology.";

            case "data":
                return "Data Science is the field of analyzing and extracting insights from data.";

            case "algorithm":
                return "An algorithm is a step-by-step procedure to solve a problem.";

            case "network":
                return "Computer networking connects multiple devices to share data.";

            case "os":
                return "Operating System manages hardware and software resources.";

            case "compiler":
                return "A compiler translates source code into machine code.";

            case "interview":
                return "For interviews, practice coding, revise basics, and stay confident.";

            case "resume":
                return "Keep your resume clear, concise, and highlight your skills.";

            case "motivation":
                return "Stay positive! Every expert was once a beginner.";

            case "time":
                return "Time management means planning and controlling how you spend time.";

            case "internet":
                return "Internet is a global network connecting millions of computers.";

            case "api":
                return "API stands for Application Programming Interface, used for communication between systems.";

            case "git":
                return "Git is a version control system used to track code changes.";

            case "docker":
                return "Docker is a tool used to create and manage containers.";

            default:
                return "Sorry, I am not trained for that question.";
        }
    }
}