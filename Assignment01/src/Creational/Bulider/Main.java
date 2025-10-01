public class Main {
    public static void main(String[] args) {
        JobApplication application = new JobApplication.JobApplicationBuilder(
                "Deep Shah",
                "dcs210504@gmail.com",
                "+91 95128 68880"
        )
        .setPortfolioLink("https://github.com/unmasked2105")
        .setCoverLetter("I am passionate about software development.")
        .setCertifications("Java, Python, Data Science")
        .build();

        System.out.println(application);
    }
}
