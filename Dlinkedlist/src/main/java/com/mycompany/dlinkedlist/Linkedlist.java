/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dlinkedlist;

/**
 *
 * @author Hp
 */
public class Linkedlist {
     Node head;
    public void append(int data) {
    Node n =new Node(data);    
     if(head==null){
      head=n;   
      return;
     }
     Node current=head;
     while(current.next!=null){
     current=current.next;    
     }
     current.next=n;
     n.prev=current;
    }
    public void display(){
     if(head==null){   
      System.out.println("The list is Empty");
    }
     Node current=head;
     while(current!=null){
     System.out.print(current.data+"-->");
     current=current.next;
     }
     System.out.println("null");
    }
    public void traversebackward(){
    Node current=head;    
    while(current.next!=null){
    current=current.next;
    }
    while(current!=null){
    System.out.print(current.data+"-->");
    current=current.prev;
    }
    System.out.println("null");
    }
    public void insertatposition(int data,int pos){
        Node n=new Node(data);
    if(pos==0){    
    n.next=head;
    if(head!=null){
    head.prev=n;
    }
    head=n;
    return;
    }
     Node current=head;
    int index=0;
    while(index<pos-1&&current!=null){
    current=current.next;    
    index++;
    }
    if(current==null){
    System.out.println("The position is not exist");
    return;
    }
    n.next=current.next;
    n.prev=current;
    if(current.next!=null){
    current.next.prev=n;
    current.next=n;
    }
    }
    public void delet(int data){
    if(head==null){
    System.out.println("the list is empty");
    return;
    }
    Node current=head;
    if(current.data==data){
    if(current.next==null){    
    head=null;
    }
    else{
    head=current.next;    
    head.prev=null;
    }
    return;
    }
    while(current!=null){
    if(current.data==data){
    current.prev.next=current.next;
    if(current.next!=null){
     current.next.prev=current.prev;
    }
    return;
    }   
    current=current.next;
    }
    System.out.println("The "+data+" is Not Founded");
    }
}
