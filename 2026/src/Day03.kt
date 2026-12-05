class Day03(override val input: List<String>) : Solution {
    override fun part1(): Int = input.withIndex().sumOf { row ->
        val rowTrees = row.value.withIndex().filter { it.value == TREE }

        rowTrees.sumOf { tree ->
            val nextTrees = rowTrees.filter { it.index > tree.index }

            nextTrees.count { nextTree ->
                val nextRow = input.getOrNull(row.index + nextTree.index - tree.index)

                // Square?
                nextRow != null && nextRow[tree.index] == TREE && nextRow[nextTree.index] == TREE
            }
        }
    }

    override fun part2(): Int {
        val allTrees = input.withIndex().flatMap { row ->
            row.value.withIndex().filter { it.value == TREE }.map { tree -> Point(x = tree.index, y = row.index) }
        }

        return allTrees.sumOf { pivotTree ->
            // Look below and backwards but never forward
            val candidateTrees = allTrees.filter { other -> other.x <= pivotTree.x && other.y > pivotTree.y }

            candidateTrees.count { candidateTree ->
                val forward = (candidateTree - pivotTree).flip().invY()

                (pivotTree + forward) in allTrees && (candidateTree + forward) in allTrees
            }
        }
    }

    companion object {
        const val TREE = '#'
    }
}
