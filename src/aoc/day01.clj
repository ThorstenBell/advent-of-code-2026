(ns aoc.day01
  (:require [aoc.util :as u]
            [clojure.string :as str]))

(defn parse [s]
  (->> (str/split-lines s)
       (map parse-long)))

(defn- by-frequency [compare-fn n items]
  (->> (frequencies items)
       (sort-by val compare-fn)
       (map key)
       (take n)))

(defn part1 [s]
  (->> (parse s) (by-frequency > 3) (reduce *)))

(defn part2 [s]
  (->> (parse s) (by-frequency < 3) (reduce *)))

(comment
  (part1 (u/example 1))
  (part1 (u/input 1))
  (part2 (u/example 1))
  (part2 (u/input 1)))