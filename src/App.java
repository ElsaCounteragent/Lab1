// Парными простыми числами называются два простых числа, разность которых равна двум, например:3 5; 5 7. 
// Напишите программу нахождения первых N таких пар. N задается в коде программы.
public class App {
    public static void main(String[] args){
        int N = 10; // Количество пар, которые осталось найти
        int firstPairContender = 3;//кандидат на первое место в паре
        int primeContender = 5;//кандидат на второе место в паре
        double lastDivider;//до какого делителя мы проверяем

        while (N > 0){ //пока мы не нашли все пары
            lastDivider = Math.sqrt(primeContender); //???я не знаю, где лучше объявлять переменную lastDivider - тут или выше
            for (int dividerContender = 3; dividerContender <= lastDivider; dividerContender += 2){
                if (primeContender % dividerContender == 0){
                    //если primeContender - не простой, то переходим к следующему prime contender, обновляем lastDivider и сбрасываем dividerContender
                    primeContender += 2;
                    lastDivider = Math.sqrt(primeContender);
                    dividerContender = 1;
                }
            } //по завершении этого цикла у нас гарантированно primeContender будет следующим простым числом после firstPrimeContender
            if(primeContender - firstPairContender == 2){ //если они - пара
                System.out.println(firstPairContender + " " + primeContender);
                N--;
            }
            //не важно, пара они или нет - теперь второе простое число становится первым, и ищем следующее простое число
            firstPairContender = primeContender;
            primeContender += 2; // += 2 т.к. четные - точно не простые
        } 
    }
}
