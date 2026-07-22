package model;

public class Job {

    private int jobId;
    private int companyId;
    private String jobRole;
    private double minGpa;
    private String requiredSkill;

    public Job() {

    }

    public Job(int jobId,
               int companyId,
               String jobRole,
               double minGpa,
               String requiredSkill) {

        this.jobId = jobId;
        this.companyId = companyId;
        this.jobRole = jobRole;
        this.minGpa = minGpa;
        this.requiredSkill = requiredSkill;

    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public double getMinGpa() {
        return minGpa;
    }

    public void setMinGpa(double minGpa) {
        this.minGpa = minGpa;
    }

    public String getRequiredSkill() {
        return requiredSkill;
    }

    public void setRequiredSkill(String requiredSkill) {
        this.requiredSkill = requiredSkill;
    }

}