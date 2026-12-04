(ns FoggyForestDay3
  (:require
   [Utils :refer [read-file]]))

(def grid (vec (map vec (read-file "src/input/day3.txt"))))

(defn backtrack-square-check [grid row col]
  (let [d (inc (min row col))]
    (vec (for [i (range 1 d)
               :let [col-edge (get-in grid [(- row i) col])
                     row-edge (get-in grid [row (- col i)])
                     diag-edge (get-in grid [(- row i) (- col i)])]
               :when (and (= col-edge \#) (= row-edge \#) (= diag-edge \#))]
           1))))

(defn calculate [grid]
  (let [rows (count grid)
        cols (count (first grid))]
    (vec (for [r (range rows)
               c (range cols)
               :let [val (get-in grid [r c])]
               :when (= val \#)]
           (backtrack-square-check grid r c)))))

(reduce + 0 (mapcat identity (calculate grid)))
