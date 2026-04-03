/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dlinkedlist;

/**
 *
 * @author Hp
 */
public class Dlinkedlist {

    public static void main(String[] args) {
    Linkedlist l=new Linkedlist();    
    l.append(10);
    l.append(20);
    l.append(40);
    l.display();
    l.traversebackward();
    l.insertatposition(30,2);
    l.display();
    l.delet(50);
    l.delet(20);
    l.display();

    }
}
