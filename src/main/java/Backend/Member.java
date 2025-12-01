package Backend;
public class Member extends Person implements Records {
    private String memberID;
    private String membershipType;
    private String status;
    public Member(String memberId, String name, String membershipType, String email, String phoneNumber, String Status) {
        super(name, email, phoneNumber);
        this.memberID = memberId;
        this.membershipType = membershipType;
        this.status = Status;
    }
    @Override
    public String lineRepresentation() {
        return this.memberID + ", " + this.getName() + ", " + this.membershipType + ", " + this.getEmail() + ", " + this.getPhoneNumber() +", "+this.status;
    }

    @Override
    public String getSearchKey() {
        return memberID;
    }
}
