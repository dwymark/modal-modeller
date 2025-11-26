package com.danielwymark.cmmodels.core.model;

import com.danielwymark.cmmodels.core.generator.Generator;

import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * Generates all finite tree-structured pointed models with root at world 0.
 *
 * A tree model (M, s) satisfies:
 * - M is acyclic
 * - s (the root) is unreachable
 * - All paths between any two worlds are unique
 * - All worlds are reachable from s
 *
 * Trees are enumerated by specifying a parent for each non-root node.
 * For a tree with n nodes labeled 0..n-1 where 0 is the root:
 * - Node i (for i > 0) has parent in {0, 1, ..., i-1}
 *
 * This yields (n-1)! distinct labeled rooted trees for n nodes.
 * The sequence of tree counts is: 1, 1, 2, 6, 24, 120, ... (factorials)
 */
public class TreeGenerator implements Generator<PointedModel> {

    private int numWorlds = 1;

    // parentConfig[i] = parent of node (i+1), constrained to 0 <= parentConfig[i] <= i
    private int[] parentConfig = new int[0];

    @Override
    public Stream<PointedModel> generate() {
        Supplier<PointedModel> supplier = () -> {
            PointedModel model = buildCurrentTree();
            advance();
            return model;
        };
        return Stream.generate(supplier);
    }

    /**
     * Constructs the tree model from the current parent configuration.
     * Each edge goes from parent to child: parent -> child
     */
    private PointedModel buildCurrentTree() {
        ModelBuilder builder = new ModelBuilder(numWorlds);

        // Build accessibility relation from parent configuration.
        // parentConfig[i] is the parent of node (i+1).
        for (int i = 0; i < parentConfig.length; i++) {
            int child = i + 1;
            int parent = parentConfig[i];
            builder.addRelation(parent, child);
        }

        Model model = builder.build();
        return new PointedModel(model, model.getWorld(0));
    }

    /**
     * Advances to the next tree configuration.
     * Treats parentConfig as a mixed-radix number where position i has radix (i+1).
     */
    private void advance() {
        // Increment parent config like a mixed-radix counter.
        // parentConfig[i] ranges from 0 to i (inclusive), so radix at position i is (i+1).
        for (int i = parentConfig.length - 1; i >= 0; i--) {
            if (parentConfig[i] < i) {
                parentConfig[i]++;
                return;
            }
            // Carry: reset this position and continue to next
            parentConfig[i] = 0;
        }

        // All configurations exhausted for current numWorlds.
        // Move to next size.
        numWorlds++;
        parentConfig = new int[numWorlds - 1];
        // Initial config is all zeros (all non-root nodes are children of root).
    }
}
