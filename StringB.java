public class StringB {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println(sb);
        sb.insert(6,"Java ");
        System.out.println(sb);
        sb.replace(6,10,"Code");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        sb.delete(5,10);
        System.out.println(sb);
    }
}
