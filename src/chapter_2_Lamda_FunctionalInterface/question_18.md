設問18


次のようなコードがある。


```
Function<Integer, Integer> a = x -> x + 2;
Function<Integer, Integer> b = x -> x * 2;

```

これらを組み合わせて、「22」という結果をコンソールに表示したい。正しいものを選べ（１つ）


A. System.out.println(a.compose(b).apply(10));


B. System.out.println(a.andThen(b).apply(10));


C. System.out.println(a.after(b).apply(10));


D. System.out.println(a.before(b).apply(10));




#andThen

```
a.andThen(b).apply(10)  
a.apply(10) → 10 + 2 = 12  
```

**b.apply(12) → 12 * 2 = 24**  



#compose  

`a.compose(b).apply(10)`  
compose は b → a の順  
つまり

**b.apply(10) → 20**  
**a.apply(20) → 22**  
→ 22 になる  



