//Применение вложенных блоков try{}
public class pr008 {
    public static void main(String [] args) {
        int[] arr1 = {4,8,16,32,64,128,256,512};
		int[] arr2 = {2,0,4,4,0,8};
		try{
			for(int i=0; i<arr1.length; i++) {
				try {
				System.out.println(arr1[i] + " / " + arr2[i] + +" : " + arr1[i]/arr2[i]);
				}
				catch (ArithmeticException exc) {
					System.out.println("Попытка деления на ноль");
				}				
			}
		}
		catch (Throwable exc) {
			System.out.println("Выход индекса за границу массива arr2");
			System.out.println("Завершение работы программы");
		}		
    }
}
