// Javaの関数型インターフェース（forEachで使う）
import java.util.function.Consumer

// JavaFXのアニメーション関連
import javafx.animation.{KeyFrame, KeyValue, Timeline}

// JavaFXアプリケーション本体
import javafx.application.Application

// JavaFXの画面・ノード関連
import javafx.scene.{Group, Node, Scene}

// 色関連
import javafx.scene.paint.Color

// 図形（円）関連
import javafx.scene.shape.{Circle, StrokeType}

// ウィンドウ（ステージ）
import javafx.stage.Stage

// 時間指定用
import javafx.util.Duration

// 乱数生成
import java.lang.Math.random

// --------------------------------------------
// エントリーポイント
// --------------------------------------------
object Main extends App {
  // JavaFXアプリケーションを起動
  // classOf[Main] で Application を継承したクラスを指定
  Application.launch(classOf[Main], args: _*)
}

// --------------------------------------------
// JavaFX アプリケーションクラス
// --------------------------------------------
class Main extends Application {

  // アプリ起動時に最初に呼ばれるメソッド
  override def start(primaryStage: Stage): Unit = {

    // 画面上のルートノード（すべての要素の親）
    val root = new Group()

    // シーン作成（幅800、高さ600、背景色は黒）
    val scene = new Scene(root, 800, 600, Color.BLACK)

    // ステージ（ウィンドウ）にシーンを設定
    primaryStage.setScene(scene)

    // 円をまとめて管理する Group
    val circles = new Group()

    // 起動パラメータ num があれば使い、なければ 30 個
    val circleNum = getParameters.getNamed.getOrDefault("num", "30").toInt

    // 指定した数だけ円を生成
    for (i <- 1 to circleNum) {

      // 半径150の円を作成（白・透明度0.05）
      val circle = new Circle(150, Color.web("white", 0.05))

      // 線は円の外側に描画
      circle.setStrokeType(StrokeType.OUTSIDE)

      // 円の枠線（白・透明度0.16）
      circle.setStroke(Color.web("white", 0.16))

      // 枠線の太さ
      circle.setStrokeWidth(4)

      // 円をグループに追加
      circles.getChildren().add(circle)
    }

    // 円グループをルートに追加
    root.getChildren().add(circles)

    // アニメーション制御用 Timeline
    val timeline = new Timeline()

    // circles に含まれる全ての円に対して処理
    circles.getChildren().forEach(new Consumer[Node] {

      // 各円に対して呼ばれる処理
      override def accept(circle: Node): Unit = {

        // アニメーションの開始と終了の状態を設定
        timeline.getKeyFrames().addAll(

          // 開始時（0秒）
          new KeyFrame(
            Duration.ZERO,
            new KeyValue(circle.translateXProperty(), random() * 800: Number),
            new KeyValue(circle.translateYProperty(), random() * 600: Number)
          ),

          // 40秒後の位置
          new KeyFrame(
            new Duration(40000),
            new KeyValue(circle.translateXProperty(), random() * 800: Number),
            new KeyValue(circle.translateYProperty(), random() * 600: Number)
          )
        )
      }
    })

    // アニメーション開始
    timeline.play()

    // ウィンドウ表示
    primaryStage.show()
  }
}
