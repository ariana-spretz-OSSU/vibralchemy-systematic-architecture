;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-reader.ss" "lang")((modname |HtDF design quiz  my solution|) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
;; PROBLEM:

;; Design a function that consumes two images and produces true if the first is larger than the second.

(require 2htdp/image)

;; Image, Image -> Boolean
;; produce true if first image is larger than the second image or false otherwise

(check-expect (larger-img? (square 50 "solid" "slateblue") (square 40 "solid" "red")) true)
(check-expect (larger-img? (square 60 "solid" "slateblue") (square 70 "solid" "red")) false)
(check-expect (larger-img? (square 50 "solid" "slateblue") (square 50 "solid" "red")) false)
(check-expect (larger-img? (circle 60 "solid" "darkgreen") (circle 50 "solid" "magenta")) true)
(check-expect (larger-img? (circle 60 "solid" "darkgreen") (circle 80 "solid" "magenta")) false)
(check-expect (larger-img? (circle 60 "solid" "darkgreen") (circle 60 "solid" "magenta")) false)
(check-expect (larger-img? (rectangle 50 30 "solid" "darkgrey") (rectangle 50 30 "solid" "lightyellow")) false)
(check-expect (larger-img? (rectangle 60 30 "solid" "darkgrey") (rectangle 50 30 "solid" "lightyellow")) false)
(check-expect (larger-img? (rectangle 40 30 "solid" "darkgrey") (rectangle 50 30 "solid" "lightyellow")) false)
(check-expect (larger-img? (rectangle 50 35 "solid" "darkgrey") (rectangle 50 30 "solid" "lightyellow")) false)
(check-expect (larger-img? (rectangle 50 55 "solid" "darkgrey") (rectangle 50 30 "solid" "lightyellow")) false)

; (define (larger-img? img) false)

; (define (larger-img? img))
;   (...img)

(define (larger-img? img1 img2)
  (and
    (> (image-width img1)
        (image-width img2))
    (> (image-height img1)
        (image-height img2))))


