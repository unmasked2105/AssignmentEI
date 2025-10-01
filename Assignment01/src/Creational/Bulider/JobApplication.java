public class JobApplication {
    // Mandatory fields
    private String name;
    private String email;
    private String phone;

    // Optional fields
    private String portfolioLink;
    private String coverLetter;
    private String certifications;

    // Private constructor to enforce Builder usage
    /*Can be defined as A private constructor is a special 
    constructor that can only be called 
    from within the class it's declared in.*/
    private JobApplication(JobApplicationBuilder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
        this.portfolioLink = builder.portfolioLink;
        this.coverLetter = builder.coverLetter;
        this.certifications = builder.certifications;
    }

    @Override
    public String toString() {
        return "JobApplication{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", portfolioLink='" + portfolioLink + '\'' +
                ", coverLetter='" + coverLetter + '\'' +
                ", certifications='" + certifications + '\'' +
                '}';
    }

    // Builder Class
    public static class JobApplicationBuilder {
        private final String name;
        private final String email;
        private final String phone;

        private String portfolioLink;
        private String coverLetter;
        private String certifications;

        // Builder constructor with mandatory fields
        public JobApplicationBuilder(String name, String email, String phone) {
            this.name = name;
            this.email = email;
            this.phone = phone;
        }

        // Optional fields setters
        public JobApplicationBuilder setPortfolioLink(String portfolioLink) {
            this.portfolioLink = portfolioLink;
            return this;
        }

        public JobApplicationBuilder setCoverLetter(String coverLetter) {
            this.coverLetter = coverLetter;
            return this;
        }

        public JobApplicationBuilder setCertifications(String certifications) {
            this.certifications = certifications;
            return this;
        }

        // Build method
        public JobApplication build() {
            return new JobApplication(this);
        }
    }
}
