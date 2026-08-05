設問25


リスト内の書籍のタイトルごとの合計金額を産出するために、以下の「insert code here」に入るコードとして正しいものを選べ（１つ）


□コード1


```
public class Book {

 private String title;
 private int price;
 public Book(String title, int price){
 
  super();
  this.title = title;
  this.price = price;
 
 }
 
 public String getTitle(){
  return title;
 }
 
 public int getPrice(){
  return price;
 }

}

```




□コード2


```
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public static void main(String[] args){

 Map<String, Integer> map = Arrays.asList(new Book("A", 1000), new Book("B", 2000), new Book("A", 500)).stream().collect(
 // insert code here
 );
 map.forEach((k,v) -> {
  System.out.println(k + ":" + v);
 }
}

```

A. reduce(Book::getPrice)


B. reduce(b -> b.getPrice))


C. summingInt(b -> b.getPrice())


D. Collectors.groupingBy(Book::getTitle, Collectors.summingInt(Book::getPrice))



#書籍のタイトルごとの合計金額を産出する  

**キー：タイトル（String）**  

**値：そのタイトルの価格合計（int）**  

になる Map を作る必要がある




Collectors.groupingBy は キーごとにグループ化し、  
Collectors.summingInt は int の合計を計算する Collector。  
