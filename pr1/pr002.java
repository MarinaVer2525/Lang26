//Возникновение исключительных ситуаций без обработки при помощи try{} и catch{}
public class pr002 {
    public static void main(Stringp[] args) {
        int[] nums =  new int[4];
        System.out.println("Перед генерацией исключения");
        nums[7] = 10;
        System.out.println("Неотображаемая строка");
		System.out.println("Попытка обращения за пределы границ массива");
        System.out.println("Выполнение программы после catch");
    }
}
