    package com.edupath.model;

    import org.springframework.format.annotation.DateTimeFormat;

    import java.time.LocalDate;

    public class Project {
        private Long id;
        private String projectName;
        private String client;
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        private LocalDate startDate;

        @DateTimeFormat(pattern = "yyyy-MM-dd")
        private LocalDate endDate;
        private double budget;
        private String status;

        public Project(Long id, String projectName, String client, LocalDate startDate, LocalDate endDate, double budget, String status) {
            this.id = id;
            this.projectName = projectName;
            this.client = client;
            this.startDate = startDate;
            this.endDate = endDate;
            this.budget = budget;
            this.status = status;
        }

        public Project() {

        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getProjectName() {
            return projectName;
        }

        public void setProjectName(String projectName) {
            this.projectName = projectName;
        }

        public String getClient() {
            return client;
        }

        public void setClient(String client) {
            this.client = client;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public void setStartDate(LocalDate startDate) {
            this.startDate = startDate;
        }

        public LocalDate getEndDate() {
            return endDate;
        }

        public void setEndDate(LocalDate endDate) {
            this.endDate = endDate;
        }

        public double getBudget() {
            return budget;
        }

        public void setBudget(double budget) {
            this.budget = budget;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
