package com.dimsseung.myresep

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class RecipeAdapter(private val dataSet: List<Recipe>, private val onItemClickListener: (Recipe) -> Unit) :
    RecyclerView.Adapter<RecipeAdapter.ViewHolder>() {

    /**
     * Provide a reference to the type of views that you are using
     * (custom ViewHolder)
     */
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val iv_poster: ImageView
        val tv_title: TextView
        val tv_difficulty: TextView
        val tv_prepTime: TextView


        init {
            // Define click listener for the ViewHolder's View
            iv_poster = view.findViewById(R.id.iv_poster)
            tv_title = view.findViewById(R.id.tv_title)
            tv_difficulty = view.findViewById(R.id.tv_difficulty)
            tv_prepTime = view.findViewById(R.id.tv_prepTime)
        }
    }

    // Create new views (invoked by the layout manager)
    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        // Create a new view, which defines the UI of the list item
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.recipe_item, viewGroup, false)

        return ViewHolder(view)
    }

    // Replace the contents of a view (invoked by the layout manager)
    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {

        // Get element from your dataset at this position and replace the
        // contents of the view with that element
        viewHolder.iv_poster.setImageResource(dataSet[position].posterResource)
        viewHolder.tv_title.text = dataSet[position].title
        viewHolder.tv_difficulty.text = dataSet[position].difficulty
        viewHolder.tv_prepTime.text = dataSet[position].prepTime.toString() + " menit"

        // Add onItemClick event to the item view
        viewHolder.itemView.setOnClickListener {
            onItemClickListener(dataSet[position])
        }
    }

    // Return the size of your dataset (invoked by the layout manager)
    override fun getItemCount() = dataSet.size

}