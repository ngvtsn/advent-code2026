(ns FuliminatingFarmlandDay2
  (:require
   [Utils :refer [read-file]]))

(def prog (vec (first (read-file "src/input/day2.txt"))))

(def waypoints {\r 1, \o 2, \y 3, \g 4, \b 5, \v 6})

(defn distance [start target]
  (let
   [b (get waypoints target)
    a (get waypoints start)
    size (count waypoints)]
    (if (= start target)
      size
      (mod (- b a) size))))

(defn distance-traveled [start p]
  (if (empty? p)
    0
    (+ (distance start (first p)) (distance-traveled (first p) (rest p)))))

(distance-traveled \r prog)

(defn farthest-waypoint [w map]
  (reduce-kv (fn [best k v]
               (let [dist (distance w k)]
                 (if (or (nil? best) (> dist (:dist best)))
                   {:key k :val v :dist dist}
                   best)))
             nil
             map))

(def freqs (frequencies prog))

(defn rearrange-prog [start map]
  (if (empty? map)
    []
    (let [rearrange (vec (repeat (get freqs start 0) start))
          next-map (dissoc map start)
          next-farthest (farthest-waypoint start next-map)]
      (into rearrange (rearrange-prog (:key next-farthest) next-map)))))

(distance-traveled \r (rearrange-prog \r waypoints))
