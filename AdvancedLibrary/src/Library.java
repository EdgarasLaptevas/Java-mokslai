public interface Library {

    void addBook(Book book);

    void addMember(Member member);

    boolean borrowBook(long memberId, long bookId, int borrowDays);

}
