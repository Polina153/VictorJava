public class ChildrenNotInitializedException extends RuntimeException {
    public ChildrenNotInitializedException(String message) {
        super(message);
        System.out.println(message);
    }
}
