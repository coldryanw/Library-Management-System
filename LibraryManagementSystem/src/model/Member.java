package model;

public class Member extends Person {
    private String membershipDate;
    private boolean active;

    public Member() {
    }

    public Member(int memberId, String name, String email, String membershipDate, boolean active) {
        super(memberId, name, email);
        this.membershipDate = membershipDate;
        this.active = active;
    }

    public int getMemberId() {
        return personId;
    }

    public void setMemberId(int memberId) {
        this.personId = memberId;
    }

    public String getMembershipDate() {
        return membershipDate;
    }

    public void setMembershipDate(String membershipDate) {
        this.membershipDate = membershipDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void borrowBook() {
        System.out.println(name + " borrowed a book.");
    }

    public void returnBook() {
        System.out.println(name + " returned a book.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Member ID: " + personId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Membership Date: " + membershipDate);
        System.out.println("Active: " + active);
    }
}