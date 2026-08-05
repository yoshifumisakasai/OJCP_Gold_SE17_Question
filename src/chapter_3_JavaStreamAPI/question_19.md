設問19

次のプログラムのinsert code hereに入るコードとして、最も適切なものを選びなさい（１つ）



```
List<Integer> list = Arrays.asList(1,2,3,4,5);
/*insert code here*/ 
result = list.stream().reduce(0, (a,b)-> a+b);


```



A. int

B. Optional<Integer>


C. Stream<Integer>


D. Integer


#ポイント

この reduce は 2引数 reduce（identity + accumulator）  
**→ 戻り値の型は identity と同じ型**  
→ identity は 0（int）
**→ しかし オートボクシングにより Integer に変換される**    
→ 結果の型は Integer


□オーバーロード  
`Optional<T> reduce(BinaryOperator<T> accumulator)`  

※今回はこのパターン  
`T reduce(T identity, BinaryOperator<T> accumulator)`  

`<U> U reduce(U identity, BiFunction<U,? super T,U> accumulator, BinaryOperator<U> combiner)`  


**最初の呼び出しでは a にまず identity（今回なら 0）が入り、その後 b にストリームの最初の要素 1 が入ります**  
**最初に a に入るのは identity（0）**  
**最初に b に入るのはストリームの先頭要素（1）**  


□reduceの内部ループ処理

```
int result = 0; // identity

for (int element : list) {
    result = (a, b) -> a + b.apply(result, element);
}

return result;
```


〇なぜ最初の a が identity の 0 になるのか？  

*→ reduce(identity, accumulator) は identity を初期蓄積値として使うと仕様で定義されているため。  *  
*→ fold-left の構造を採用しているため。*    
**identity は「畳み込みの初期値」なので、最初の a に必ず identity が入る**  