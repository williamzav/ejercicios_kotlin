
fun main() {
    tres(10,10,12)
    calculadora(430.30 ,true)
    conversor(71.9,"Matematicas")
}
//Conversor de notas numericas
fun conversor(a :Double ,curso : String) {
    if (a <= 100.0 && a >= 90.0) {
        return println("Curso $curso" + " Nota: $a A(Excelente)")
    } else if (a <= 89.9 && a >= 80.0) {
        return println("Curso $curso" + " Nota: $a B(Notable)")
    } else if (a <= 79.9 && a >=70.0){
        return println("Curso $curso" + " Nota: $a C(Aprobado)")
    }else if (a<=69.9 && a>=60.0){
        return println("Curso $curso" + " Nota: $a D(Aprobado minimo)")
    }else if (a<59.9){
        return println("Curso $curso" + " Nota: $a F(Reprobado)")
    }
}

//Calculadora de descuentos
fun calculadora(numero: Double ,res : Boolean){
    if (res==true) {
        if (numero > 500.0){
            return println("Monto original " + numero + " descuento de 25% total " + (numero - (numero * .25)))
        }else if(numero>=200.0 && numero <=499.99){
            return println("Monto original " + numero + " descuento de 15% total " + (numero - (numero * .15)))
        }else if(numero>=50.0 && numero <=199.99){
            return println("Monto original " + numero + " descuento de 10% total " + (numero - (numero * .10)))
        }else if(numero<50.0){
            return println("Monto original " + numero + " descuento de 5% total " + (numero - (numero * .5)))
        }
    }else{
        if (numero > 500.0){
            return println("Monto original " + numero + " descuento de 15% total " + (numero - (numero * .15)))
        }else if (numero<=200.0 && numero <=499.99){
            return println("Monto original " + numero + " descuento de 10% total " + (numero - (numero * .10)))
        }else if(numero<=199.99){
            return println("Sin descuento , Total a pagar " +numero)
        }
    }
}

//cual de los 3 digitos esm mayor
fun tres(a : Int, b : Int ,c : Int) {
    if (a>b && a>c) {
        return println("El mayor es " +a)
    }else if (b>a && b>c) {
        return println("El mayor es " +b)
    }else if (c>a && c>a) {
        return println("El mayor es " +c)
    }else{
        return println("Los tres numeros son iguales:" + a )
    }
}
