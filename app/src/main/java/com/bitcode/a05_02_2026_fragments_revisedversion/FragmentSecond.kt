package com.bitcode.a05_02_2026_fragments_revisedversion

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.bitcode.a05_02_2026_fragments_revisedversion.databinding.FragmentFirstBinding
import com.bitcode.a05_02_2026_fragments_revisedversion.databinding.FragmentSecondBinding

class FragmentSecond : Fragment() {

    private lateinit var fragmentSecondBinding: FragmentSecondBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        fragmentSecondBinding = FragmentSecondBinding.inflate(inflater)

        fragmentSecondBinding.btnBack.setOnClickListener {

            //way 2 - through activity

            (requireActivity() as MainActivity).setDataToFragmentFirst(
                fragmentSecondBinding.edtCity.text.toString()
            )

            //way 1 - parent fragment manager
//            val fragmentFirstView =
//                (parentFragmentManager.findFragmentById(R.id.fragmentFirst) as FragmentFirst).view
//
//            fragmentFirstView?.findViewById<TextView>(R.id.txtCity)?.text =
//                (fragmentSecondBinding.edtCity.text.toString())
        }
        return fragmentSecondBinding.root
    }
}