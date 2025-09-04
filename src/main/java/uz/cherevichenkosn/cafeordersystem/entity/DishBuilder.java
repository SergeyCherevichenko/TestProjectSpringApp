package uz.cherevichenkosn.cafeordersystem.entity;


public class DishBuilder {
    public Dish dishBuild(String name, String pathImage, int cost, int count){
        return new Dish(name, pathImage, cost, count);
    }
}
