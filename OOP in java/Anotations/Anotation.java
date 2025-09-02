// Anotations : 

// For that type of problem we will use the Anotations 
// "Belongs" & "Belongs" classes 
class A {
    // Belongs
    public void showTheDataWhichBelongsToThisClass() {
        System.out.println("In A Show");
    }
}

class B extends A {
    // Belongs
    @Override // this is the anotations

    public void showTheDataWhichBelongsToThisClass() {
        System.out.println("In B Show");
    }

}

class Anotation {
    public static void main(String[] args) {

        B obj = new B();
        obj.showTheDataWhichBelongsToThisClass();
    }
}