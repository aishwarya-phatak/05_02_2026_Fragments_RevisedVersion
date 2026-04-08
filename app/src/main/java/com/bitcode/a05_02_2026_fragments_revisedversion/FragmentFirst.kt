package com.bitcode.a05_02_2026_fragments_revisedversion

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.bitcode.a05_02_2026_fragments_revisedversion.databinding.FragmentFirstBinding

class FragmentFirst : Fragment() {

    private lateinit var fragmentFirstBinding: FragmentFirstBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        fragmentFirstBinding = FragmentFirstBinding.inflate(inflater)

        fragmentFirstBinding.btnNext.setOnClickListener {

            //way 2

            (requireActivity() as MainActivity).setDataToFragmentSecond(
                fragmentFirstBinding.edtName.text.toString()
            )


            //way 1 -- parent fragment manager

//            val fragmentSecondView =
//                (parentFragmentManager.findFragmentById(R.id.fragmentSecond) as FragmentSecond).view
//
//            fragmentSecondView?.findViewById<TextView>(R.id.txtName)?.text =
//                fragmentFirstBinding.edtName.text.toString()
        }
        return fragmentFirstBinding.root
    }
}