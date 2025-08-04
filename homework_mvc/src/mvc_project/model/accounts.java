package mvc_project.model;

public class accounts {
    private int id;
    private String actNumber;
    private String actName;
    private String actNo;
    private double balance;
    private double overLimit;
    private boolean isDeleted;
    private boolean isHide;
    private int custId;
    private Integer accountType; // Nullable

    public accounts() {}

    public accounts(int id, String actNumber, String actName, String actNo, double balance, double overLimit,
                    boolean isDeleted, boolean isHide, int custId, Integer accountType) {
        this.id = id;
        this.actNumber = actNumber;
        this.actName = actName;
        this.actNo = actNo;
        this.balance = balance;
        this.overLimit = overLimit;
        this.isDeleted = isDeleted;
        this.isHide = isHide;
        this.custId = custId;
        this.accountType = accountType;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getActNumber() { return actNumber; }
    public void setActNumber(String actNumber) { this.actNumber = actNumber; }

    public String getActName() { return actName; }
    public void setActName(String actName) { this.actName = actName; }

    public String getActNo() { return actNo; }
    public void setActNo(String actNo) { this.actNo = actNo; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public double getOverLimit() { return overLimit; }
    public void setOverLimit(double overLimit) { this.overLimit = overLimit; }

    public boolean isDeleted() { return isDeleted; }
    public void setDeleted(boolean deleted) { isDeleted = deleted; }

    public boolean isHide() { return isHide; }
    public void setHide(boolean hide) { isHide = hide; }

    public int getCustId() { return custId; }
    public void setCustId(int custId) { this.custId = custId; }

    public Integer getAccountType() { return accountType; }
    public void setAccountType(Integer accountType) { this.accountType = accountType; }
}