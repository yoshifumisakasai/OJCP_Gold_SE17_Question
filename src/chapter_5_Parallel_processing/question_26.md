設問26


Flow APIにおけるPublisherとSubscriberの正しい処理の流れを表しているものはどれか。正しいものを選べ（１つ）


A. ①Subscriber ⇒ Publisher#subscribe()
   ②Publisher ⇒ Subscriber#onNext()
   ③Subscriber ⇒ subscription#request()
   ④Publisher ⇒ Subsriber#onComplete()
   
   
B. ①Publisher ⇒ Subscriber#onSubscribe(subscription)
   ②Subscriber ⇒ subscription#request(3)
   ③Publisher ⇒ Subscriber#onNext(...)×3回
   ④Publisher ⇒ Subsriber#onComplete()
   
   
C. ①Publisher ⇒ Subscriber#onNext()
   ②Subscriber ⇒ subscription#request()
   ③Publisher ⇒ Subsriber#onSubscribe()
   ④Publisher ⇒ Subsriber#onComplete()
   
   
D. ①main ⇒ Publisher#subscribe(Subscriber)
   ②Publisher ⇒ Subscriber#onSubscribe(subscription)
   ③Publisher ⇒ Subscriber#onNext()
   ④Subscriber ⇒ subscription#request()
   ⑤Publisher ⇒ Subsriber#onComplete()
   
   
#Java Flow API（Reactive Streams）の 正しい処理順序

1)Publisher → Subscriber#onSubscribe(subscription)  
購読開始。Subscription が渡される。

2)Subscriber → subscription.request(n)  
Subscriber が「何件欲しいか」を Publisher に要求する（背圧）。

3)Publisher → Subscriber#onNext(item) × n 回
Publisher は要求された件数だけデータを送る。

4)Publisher → Subscriber#onComplete()  
全て送信し終えたら完了通知。


#Java 9 以降で使える標準 Flow API を使ったサンプル


□コード

```
import java.util.concurrent.Flow;
import java.util.concurrent.SubmissionPublisher;

public class FlowExample {
    public static void main(String[] args) throws Exception {

        // Publisher（標準の SubmissionPublisher を利用）
        SubmissionPublisher<String> publisher = new SubmissionPublisher<>();

        // Subscriber を登録
        MySubscriber subscriber = new MySubscriber();
        publisher.subscribe(subscriber);

        // データを送信
        publisher.submit("Hello");
        publisher.submit("World");
        publisher.submit("Flow API");

        // 完了通知
        publisher.close();

        // 少し待つ（非同期処理のため）
        Thread.sleep(500);
    }

    // Subscriber 実装
    static class MySubscriber implements Flow.Subscriber<String> {

        private Flow.Subscription subscription;

        @Override
        public void onSubscribe(Flow.Subscription subscription) {
            System.out.println("onSubscribe");
            this.subscription = subscription;

            // ★ここで request(n) を呼ぶのが正しい流れ
            subscription.request(1); // まず1件要求
        }

        @Override
        public void onNext(String item) {
            System.out.println("onNext: " + item);

            // ★次のデータを要求（背圧）
            subscription.request(1);
        }

        @Override
        public void onError(Throwable throwable) {
            System.out.println("onError: " + throwable);
        }

        @Override
        public void onComplete() {
            System.out.println("onComplete");
        }
    }
}


```