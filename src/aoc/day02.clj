(ns aoc.day02
  (:require [aoc.util :as u]
            [clojure.string :as str]))

(def colours "roygbv")

(defn steps [[from to]]
  (let [d (mod (- (str/index-of colours to)
                  (str/index-of colours from))
               (count colours))]
    (if (zero? d)
      (count colours)
      d)))

(defn part1 [s]
  (->> s
       (partition 2 1)
       (map steps)
       (reduce +)))

(defn furthest-order [s]
  (loop [current   \r
         remaining s
         result    []]
    (if (empty? remaining)
      (apply str result)
      (let [next-colour (apply max-key #(steps [current %]) remaining)]
        (recur next-colour
               (str/replace-first remaining (str next-colour) "")
               (conj result next-colour))))))

(defn part2 [s]
  (->> s
       furthest-order
       (partition 2 1)
       (map steps)
       (reduce +)))

(comment
  (part1 (str "r" "vbgyor"))
  (part1 (str "r" (u/input 2)))
  (part2 (str "r" "roygbvroygbvroygbv"))
  (part2 (str "r" (u/input 2))))