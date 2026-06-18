package id.ac.stiki.doleno.letssinau
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class MemoryCardAdapter(
    private val context: Context,
    private val cards: List<MemoryCard>,
    private val onClick: (Int) -> Unit
) : RecyclerView.Adapter<MemoryCardAdapter.CardViewHolder>() {

    inner class CardViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgCard: ImageView = view.findViewById(R.id.imgCard)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_card_memory, parent, false)
        return CardViewHolder(view)
    }

    override fun getItemCount() = cards.size

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        val card = cards[position]

        if (card.isOpen || card.isMatched) {
            holder.imgCard.setImageResource(card.imageRes)
        } else {
            holder.imgCard.setImageResource(R.drawable.card_back)
        }

        holder.itemView.setOnClickListener {
            onClick(position)
        }
    }
}
