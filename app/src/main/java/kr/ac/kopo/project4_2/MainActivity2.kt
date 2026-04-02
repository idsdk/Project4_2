package kr.ac.kopo.project4_2

import android.R
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioGroup
import android.widget.Switch
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {
    var switchStart: Switch? = null
    var linearSub: LinearLayout? = null
    var rg: RadioGroup? = null
    var imgv: ImageView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        switchStart = findViewById<Switch?>(R.id.switch_start)
        linearSub = findViewById<LinearLayout?>(R.id.linear_sub)
        val btnFinish = findViewById<Button?>(R.id.btn_finish)
        val btnFirst = findViewById<Button?>(R.id.btn_first)
        rg = findViewById<RadioGroup?>(R.id.rg)
        imgv = findViewById<ImageView?>(R.id.imgv)

        btnFinish.setOnClickListener(btnListener)
        btnFirst.setOnClickListener(btnListener)

        switchStart!!.setOnCheckedChangeListener(checkListener)
        rg!!.setOnCheckedChangeListener(rgListener)
    }

    var rgListener: RadioGroup.OnCheckedChangeListener =
        object : RadioGroup.OnCheckedChangeListener {
            override fun onCheckedChanged(group: RadioGroup, checkedId: Int) {
                var imgRes = 0
                if (checkedId == R.id.rb_puppy) imgRes = R.drawable.puppy
                else if (checkedId == R.id.rb_cat) imgRes = R.drawable.cat
                else imgRes = R.drawable.rabbit

                imgv!!.setImageResource(imgRes)
            }
        }

    var checkListener: CompoundButton.OnCheckedChangeListener =
        object : CompoundButton.OnCheckedChangeListener {
            override fun onCheckedChanged(buttonView: CompoundButton, isChecked: Boolean) {
                if (isChecked) linearSub!!.setVisibility(View.VISIBLE)
                else linearSub!!.setVisibility(View.INVISIBLE)
            }
        }

    var btnListener: View.OnClickListener = object : View.OnClickListener {
        override fun onClick(v: View) {
            val clickedId = v.getId()
            if (clickedId == R.id.btn_finish) finish()
            else {
                switchStart!!.setChecked(false)
                rg!!.clearCheck()
                imgv!!.setImageResource(0)
            }
        }
    }
}