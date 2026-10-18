package assignment2;

import java.lang.reflect.Array;
import java.util.*;
import java.io.*;

class HT implements java.io.Serializable {
    static final class Node {
        Object key;
        Node next;
        int count;
        // Object value;
        Node(Object k, Node n ) {
            key = k;
            next = n;
            count = 1;
        }
    }
    Node[] table = new Node[8]; // always a power of 2
    int size = 0;

    boolean contains(Object key) {
        int h = key.hashCode();
        int i = h & (table.length - 1);
        for (Node e = table[i]; e != null; e = e.next) {
            if (key.equals(e.key))
                return true;
        }
        return false;
    }


//==========================================================================================================================


//    INVERSE DOCUMENT FREQUENCY ->  (total number of documents / the number of documents containing that word ), and then taking the logarithm of that quotient

    double idf(String word, HT documentFrequency, int totalPages) {

        int df = documentFrequency.getCount(word); // documentfrequency has all the word counted once per page , coz addallhash nodes to nodes

        if (df == 0) {
            return 0;
        }
        double ratio = (double) totalPages / df;

        return Math.log(ratio);
    }

    double compare(HT b , HT documentFrequency , int totalpages) {

        double numerator = 0;
        double sumsquareA =0;
        double sumsquareB =0;
        double similarity ;

        for (int i = 0; i < this.table.length; i++) {
            for (Node e = this.table[i]; e != null; e = e.next) {

                String word = (String) e.key;

                int tfA = e.count;
                int tfB = b.getCount(word);

                double idf = idf(word, documentFrequency , totalpages);

                double weightA = tfA * idf;
                double weightB = tfB * idf;

                numerator += weightA * weightB;
                sumsquareA += weightA * weightA;
            }
        }
        //for denominator
        for (int x = 0 ; x < b.table.length; x++){
            for (Node e = b.table[x]; e != null; e = e.next) {

                int tfB = e.count;

                double idf = idf((String) e.key , documentFrequency , totalpages);

                double weightB = tfB * idf;

                sumsquareB += weightB * weightB;
            }
        }
        if (sumsquareA == 0 || sumsquareB == 0) {
            return 0;
        }
        similarity = numerator/ Math.sqrt(sumsquareA * sumsquareB);
        return similarity;
    }

//==========================================================================================================================




    void add(Object key) {
        int h = key.hashCode();
        int i = h & (table.length - 1);
        for (Node e = table[i]; e != null; e = e.next) {
            if (key.equals(e.key)){
                e.count ++;
                return;}
        }
        table[i] = new Node(key, table[i]);
        ++size;
        if ((float)size/table.length >= 0.75f)
            resizeV2();
    }

    void addAll(String[] words) {
        for (int i = 0; i < words.length; i++) {
            add(words[i]);
        }
    }

    void addAllHash(HT ht1){
        for (int i = 0; i < table.length; ++i)
            for (Node e = table[i]; e != null; e = e.next){
                ht1.add(e.key);
            }
    }

    int getCount(String word) {
        int h = word.hashCode();
        int i = h & (table.length - 1);
        for (Node e = table[i]; e != null; e = e.next) {
            if (word.equals(e.key)) {
                return e.count;
            }
        }
        return 0;
    }

    void resize() {
        Node[] oldTable = table;
        int oldCapacity = oldTable.length;
        int newCapacity = oldCapacity << 1;
        Node[] newTable = new Node[newCapacity];
        for (int i = 0; i < oldCapacity; ++i) {
            for (Node e = oldTable[i]; e != null; e = e.next) {
                int h = e.key.hashCode();
                int j = h & (newTable.length - 1);
                newTable[j] = new Node(e.key, newTable[j]);
            }
        }
        table = newTable;
    }
    void resizeV2() { // avoids unnecessary creation
        Node[] oldTable = table;
        int oldCapacity = oldTable.length;
        int newCapacity = oldCapacity << 1;
        Node[] newTable = new Node[newCapacity];
        for (int i = 0; i < oldCapacity; ++i) {
            Node e = oldTable[i];
            while (e != null) {
                Node next = e.next;
                int h = e.key.hashCode();
                int j = h & (newTable.length - 1);
                e.next = newTable[j];
                newTable[j] = e;
                e = next;
            }
        }
        table = newTable;
    }

    void remove(Object key) {
        int h = key.hashCode();
        int i = h & (table.length - 1);
        Node e = table[i], p = null;
        while (e != null) {
            if (key.equals(e.key)) {
                if (p == null)
                    table[i] = e.next;
                else
                    p.next = e.next;
                break;
            }
            p = e;
            e = e.next;
        }
    }

    void printAll() {
        for (int i = 0; i < table.length; ++i)
            for (Node e = table[i]; e != null; e = e.next)
                System.out.println(e.key + "-->"+ e.count);
    }
    Map getMap(){
        Map<String, Integer> map = new  HashMap<>();
        for (int i = 0; i < table.length; ++i)
            for (Node e = table[i]; e != null; e = e.next){
                   map.put(e.key.toString() , e.count);
            }
        return map;
    }


    private void writeObject(ObjectOutputStream s) throws Exception {
        s.defaultWriteObject();
        s.writeInt(size);
        for (int i = 0; i < table.length; ++i) {
            for (Node e = table[i]; e != null; e = e.next) {
                s.writeObject(e.key);
            }
        }
    }
    private void readObject(ObjectInputStream s) throws Exception {
        s.defaultReadObject();
        int n = s.readInt();
        for (int i = 0; i < n; ++i)
            add(s.readObject());
    }






    public static void main(String[] args) {
        HT ht = new HT();
        String[] words = {"cat", "dog", "cat", "bird", "cat", "dog"};
        ht.addAll(words);
        HT ht1 = new HT();
        ht.addAllHash(ht1);
        ht1.printAll();



    }
}

