//Генерация исключения внутри метода genException() класса ExcMeth, а перехват происходит в методе main() класса class pr001
class ExcMeth {
	static void genException() {
		int[] nums =  new int[4];
		System.out.println("Перед генерацией исключения");
        //Генериируем исключение, связанное с выходом за границы массива
        nums[9] = 10;
        System.out.println("Неотображаемая строка");
	}
}
public class pr001 {
    public static void main(String [] args) {
        try {
            ExcMeth.genException();
			System.out.println("Неотображаемая строка");
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            //Перехват исключения
            System.out.println("Попытка обращения за пределы границ массива");
        }
        System.out.println("Выполнение программы после catch");
    }
}
