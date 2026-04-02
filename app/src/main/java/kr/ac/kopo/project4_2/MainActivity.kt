package kr.ac.kopo.project4_2

import android.R
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var checkStart: CheckBox? = null
    var linearSub: LinearLayout? = null
    var rg: RadioGroup? = null
    var imgv: ImageView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById<View?>(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })
        checkStart = findViewById<CheckBox?>(R.id.check_start)
        linearSub = findViewById<LinearLayout?>(R.id.linear_sub)
        val btnDone = findViewById<Button?>(R.id.btn_done)
        rg = findViewById<RadioGroup?>(R.id.rg)
        imgv = findViewById<ImageView?>(R.id.imgv)

        btnDone.setOnClickListener(btnListener)

        checkStart!!.setOnCheckedChangeListener(checkListener)
    }

    var checkListener: CompoundButton.OnCheckedChangeListener =
        object : CompoundButton.OnCheckedChangeListener {
            override fun onCheckedChanged(buttonView: CompoundButton, isChecked: Boolean) {
                if (isChecked) linearSub!!.setVisibility(View.VISIBLE)
                else linearSub!!.setVisibility(View.INVISIBLE)
            }
        }

    var btnListener: View.OnClickListener = object : View.OnClickListener {
        override fun onClick(v: View?) {
            val checkedId = rg!!.getCheckedRadioButtonId()
            var imgRes = 0
            if (checkedId == R.id.rb_puppy) imgRes = R.drawable.puppy
            else if (checkedId == R.id.rb_cat) imgRes = R.drawable.cat
            else imgRes = R.drawable.rabbit

            imgv!!.setImageResource(imgRes)
        }
    }
}