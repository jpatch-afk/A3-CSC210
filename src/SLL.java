/**
 * Class to implement a singly linked list
 *
 * @author Jenna Paczkowski
 * @version Fall 2025
 */

 public class SLL<T> implements Phase1SLL<T>, Phase2SLL<T>, Phase4SLL<T>{

    //Phase 1
    private NodeSL<T> head; 
    private NodeSL<T >tail; 

    /**
     * Constructor to initiate an empty list 
     */
    public SLL() {
        this.head = null;
        this.tail = null;
    }
  
    /**
     * Accessor for the head node
     * @return Head Node
     */
    public NodeSL<T> getHead() {

        return this.head;
    }

    /**
     * Accessor for the tail node
     * @return Tail Node
     */
    public NodeSL<T> getTail() {
        return this.tail; 
    }

    /**
     * Checks whether the head is empty 
     * @return whether the list is empty
     */
    public boolean isEmpty() {
        return (head == null);
    }

    /**
     * Adds the given element to the beginning of the list 
     * @param v element to be added 
     */
    public void addFirst(T v) {
        NodeSL<T> item = new NodeSL<>(v, head);
        head = item; 
        if(item.getNext() == null) {
            tail = item;
        } 
    }

    /**
     * 
     * @return a String version of the Linked List
     */
    public String toString(){
        
        String stringLinkedList = "[";

        for (NodeSL<T> item = head; item != null; item = item.getNext()) {
            stringLinkedList += item.getData();
            if (item.getNext() != null) {
                stringLinkedList += ", ";
            }
        }

        stringLinkedList += "]";

        return stringLinkedList; 
    }

    //Phase 2 

    /**
     * Adds a new node to the end of the list
     * @param v item to be added
     */
    public void addLast(T v){
        NodeSL<T> newTail = new NodeSL<>(v, null);

        if (isEmpty()) {
            head = newTail;
            tail = newTail;
        }
        else {
            tail.setNext(newTail);
            tail = newTail;
        }
    }

    /**
     * Adds a new item after the given location
     * @param here location the item is added after
     * @param v item to be added
     */
    public void addAfter(NodeSL<T> here, T v){
        for(NodeSL<T> item = head; item != null; item = item.getNext()){
            if(item == here) {
                if(item.getNext() != null){
                    item.setNext(new NodeSL<T> (v, item.getNext()));
                }
                else {
                    NodeSL<T> newItem = new NodeSL<>(v, item.getNext());
                    item.setNext(newItem);
                    tail = newItem;
                }
            }
        }
    }

    /**
     * Removes the head of the list and makes the item after it the new head
     * @return the first node of the list that was removed
     */
    public T removeFirst(){
        if (isEmpty()){
            throw new MissingElementException();
        }
        T oldHead = head.getData();
        head = head.getNext(); 
        return oldHead;
    }

    /**
     * Removes the last node of the list and the node before it becomes the new tail 
     * @return the last node of the list that was removed
     */
    public T removeLast(){
        if (isEmpty()) {
            throw new MissingElementException(); 
        }
        T oldTail = tail.getData(); 

        for (NodeSL<T> item = head; item != null; item = item.getNext()) {
            if (item.getNext() == tail){
                tail = item;
                item.setNext(null); 
            }
        
            //if the list is empty
            else if(item == head && item == tail){
                head = null;
                tail = null;
            }
    }   
        return oldTail;
        
    }
  
    /**
     * Remove an item after the specified 
     * @param here the address before the removed element  
     * @return the removed item from the list
     */
    public T removeAfter(NodeSL<T> here){

        T removeItem = null; 

        for (NodeSL<T> item = head; item != null; item = item.getNext()) {
            if(isEmpty()) {
                throw new MissingElementException();
            }
            else if (here == null){
                removeItem = tail.getData();
                head = null;
            }
            else {
                removeItem = here.getNext().getData();
                if (here.getNext().getNext() != null) {
                    here.setNext(here.getNext().getNext());
                    if (here.getNext() == null){
                        tail = here.getNext();
                    }
                }
                else if(here.getNext().getNext() == null) {
                    here.setNext(null);
                    tail = here;
                }
            }
        }
        return removeItem;
    }

    /**
     * Returns the length of the list 
     * @return size of the list
     */
    public int size(){

        int length = 0; 

        for(NodeSL<T> item = head; item != null; item = item.getNext()) {
            length++;
        } 

        return length; 
    }

    //Phase 4

    /**
     * Copy constructor
     * @param list the list to make a copy of
     */
    public SLL(SLL<T> list){
        SLL<T> copyList = new SLL<>();
        
        copyList.addFirst(head.getData()); 

        for(NodeSL<T> item = head; item != null; item = item.getNext()){
            copyList.addAfter(item, item.getData());
        }
    }

    /**
     * Makes a copy of elements from the original list
     * @param here starting point of copy
     * @param n number of items to copy
     * @return the copied list
     * @throws MissingElementException if the number of items to copy is more than the actual size of the list
     */
    public SLL<T> subseqByCopy(NodeSL<T> here, int n){
        //New list that will hold the splice
        SLL<T> newList = new SLL<>();

        //List that contains the deep copy of the list
        SLL<T> list = new SLL<>(this);

        if(n > list.size()) {
            throw new MissingElementException();
        }
        else {
            newList.addFirst(here.getData());

            here = here.getNext();

            for(int i = 0; i < n - 1; i++){
                newList.addLast(here.getData());
                here = here.getNext();
            }
        }
        return newList;
    }

    /**
     * Places copy of the provided list into this after the specified node.
     * @param list the list to splice in a copy of
     * @param afterHere marks the position in this where the new list should go
     * @throws SelfInsertException if this is equal to the passed list parameter
     */
    public void spliceByCopy(SLL<T> list, NodeSL<T> afterHere){

        SLL<T> newList = new SLL<>(list);

        //if we try to splice the list and it is equal to this
        if(this.equals(list)){
            throw new SelfInsertException();
        }
        //if afterHere is null, it gets put into the beginnning
        else if(afterHere == null){
            NodeSL<T> addNew = list.getHead();
            this.addFirst(addNew.getData());
            NodeSL<T> prevItem = this.getHead();

            for(NodeSL<T> item = newList.getHead().getNext(); item != null; item = item.getNext()){
                this.addAfter(prevItem, item.getData());
                prevItem = prevItem.getNext();
            }
        }
        //if list is not empty (or equal to this) and afterHere is not null 
        else if(!list.isEmpty()){
            NodeSL<T> newNode = afterHere;
            T copyItem = newList.getHead().getData();
            this.addAfter(afterHere, copyItem);
            newNode = newNode.getNext();
            for(NodeSL<T> item = newList.getHead().getNext(); item != null; item = item.getNext()){
                newList.addAfter(newNode, item.getData());
                newNode = newNode.getNext();
            }
        }
    }

    /**
     * Extracts a subsequence of nodes and returns them as a new list
     * @param afterHere marks the node just before the extraction
     * @param toHere marks the node where the extraction ends
     * @return the new list
     */
    public SLL<T> subseqByTransfer(NodeSL<T> afterHere, NodeSL<T> toHere){
        SLL<T> newList = new SLL<>();

        if(afterHere == null) {
            for(NodeSL<T> item = head; item != toHere.getNext(); item = item.getNext()) {
                newList.addLast(item.getData()); 
            }
            for(int i = 0; i < newList.size() - 1; i++) {
                head.setNext(head.getNext().getNext());
            }
            removeFirst(); 

        }   else {
                for(NodeSL<T> item = afterHere.getNext(); item != toHere.getNext(); item = item.getNext()) {
                    newList.addLast(item.getData()); 
                }
                for(int i = 0; i < newList.size(); i++) {
                    afterHere.setNext(afterHere.getNext().getNext());
                }
            }

        return newList;
    }

    /**
     * Takes the provided list and inserts its elements into this
   *  after the specified node.  The inserted list ends up empty.
     * @param list the list to splice in.  Becomes empty after the call
     * @param afterHere Marks the place where the new elements are inserted
     * @throws  SelfInsertException if this is equal to the list passed in the parameter
     */
    public void spliceByTransfer(SLL<T> list, NodeSL<T> afterHere){
        NodeSL<T> afterNode = afterHere;

        if(this.equals(list)) {
            throw new SelfInsertException();
        }
        else if (afterHere == null) {
            for (int i = 0; i < list.size() + 1; i++) {
                this.addFirst(list.tail.getData());
                list.removeLast();
            }

        } else {
            for (int i = 0; i < list.size() + 1; i++) {
                this.addAfter(afterNode, list.getHead().getData());
                afterNode = afterNode.getNext();
                list.removeFirst();
            }
        }
    }
}