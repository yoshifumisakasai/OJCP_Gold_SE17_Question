設問6

OptionalクラスのifPresentOrElseメソッドに渡す引数の型の組み合わせとして、正しいものを選べ（１つ）


A. Consumer、Runnable


B. Supplier、Runnable


C. Consumer、Function  


D. Supplier、Function



#ifPresentOrElse のシグネチャ 

```
void ifPresentOrElse(Consumer<? super T> action,
                     Runnable emptyAction)
```

**値があるときの処理は Consumer、値がないときの処理は Runnable を渡す**  

