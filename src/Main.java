// Задание 1
class Calculator {
    // Сложение двух чисел
    int add(int a, int b) {
        return a + b;
    }

    // Сложение трёх чисел
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Сложение двух чисел с плавающей точкой
    double add(double a, double b) {
        return a + b;
    }
}

// Задание 2
class Animal {
    void makeSound() {
        System.out.println("Животное издаёт звук");
    }
}

class Dog extends Animal {
    void makeSound() {  // Переопределяем метод
        System.out.println("Собака лает");
    }
}

class Cat extends Animal{
    // Будет ошибка "The return type is incompatible with Animal.makeSound()"
    /*
    int makeSound(){
        System.out.println("Кот маяукает");
    }
    */
}

// Задание 3
class Bird extends Animal{
    // Допустим ошибку в названии функции
    // Тогда, написав аннотацию @Override компилятор выдаст нам ошибку
    @Override
    void makesound(){
        System.out.println("Птица чирикает");
    }
}

public class Main {
    public static void main(String[] args) {
        // Задание 1
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3)); // 5
        System.out.println(calc.add(1, 2, 3)); // 6
        System.out.println(calc.add(2.5, 3.5)); // 6.0

        // Задание 2
        Animal animal = new Animal();
        Animal dog = new Dog();
        animal.makeSound();
        dog.makeSound();
        
        // Задание 3
        /*
        Компилятор проверяет, что метод действительно переопределяет метод суперкласса.
        Если случайно изменить имя метода или параметры — компилятор выдаст ошибку.
        */

    }
}
