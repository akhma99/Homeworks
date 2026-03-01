public class CustomsTerminal {

    static void inspectCargo(CargoBay<? extends Cargo> list){
        for (int i=0; i<list.getSize();i++){
            System.out.println((list.get(i)).getName());
        }
    }

    static void loadHumanitarianApples(CargoBay<? super Fruit> list){
        list.add(new Fruit("Яблоко",1,"Червивое","Коричневое"));
        list.add(new Fruit("Яблоко",1,"Антоновка","Красное"));
    }

    static <T> void transferCargo(CargoBay<? extends T> sourse, CargoBay<? super T> dest){
        for (int i = 0; i<sourse.getSize();i++){
            dest.add(sourse.get(i));
        }
    }


}
