package lab1;

/*
Exercise 4

Self-Referential Data
The HtDP book includes the data definition for Ancestor Trees:

;; An Ancestor Tree (AT) is one of
;; -- 'unknown
;; -- (make-tree Person AT AT)

;; A Person is defined as above
Convert this data definition into Java classes and interfaces.
What options do you have for how to translate this into Java?
Make examples of ancestor trees that in at least one branch cover at least three generations.
 */

/*
           VibralchemyEngine
             /           \
          DSPFilter    UIControls
          /      \       /      \
  CoreMath   AudioIO  CoreMath  GraphicsBase


class diagram:
                +-----------------------------------+

               |                 IAT               |
               +-----------------------------------+
                        ^                 ^

                        |                 |
         +--------------+                 +--------------+

         |                                               |
+-----------------+                       +---------------------------------+

|   BasePackage   |                       |        CompositePackage         |
+-----------------+                       +---------------------------------+

| String name     |                       | String name                     |
+-----------------+                       | String version                  |
                                          | IATPackage leftDep  ------------+---> IATPackage
                                          | IATPackage rightDep ------------+---> IATPackage
                                          +---------------------------------+
*/
// to represent an ancestor tree
interface IAT { };

// to represent a base package of an ancestor tree
class BasePackage implements IAT {
    BasePackage() {};
}

// to represent a package with the package's ancestor tree
class CompositePackage implements IAT {
    String name;
    String version;
    IAT leftDep;
    IAT rightDep;

    CompositePackage(String name, String version, IAT leftDep, IAT rightDep) {
        this.name = name;
        this.version = version;
        this.leftDep = leftDep;
        this.rightDep = rightDep;
    }
}

// examples and tests for the class hierarchy that represents
// ancestor trees
public class ExamplesIATPackage {
    ExamplesIATPackage() {}
    IAT basepackage = new BasePackage();
    IAT dpsfilter = new CompositePackage("DPSFilter", "1", this.basepackage, this.basepackage);
    IAT uicontrols = new CompositePackage("UIControls", "2", this.basepackage, this.basepackage);
    IAT vibralchemyengine = new CompositePackage("VibralchemyEngine", "1", this.dpsfilter, this.uicontrols);
}
